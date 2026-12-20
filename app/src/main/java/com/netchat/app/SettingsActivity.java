package com.netchat.app;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.FirebaseApp;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.regex.*;
import org.json.*;

public class SettingsActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private boolean dark = false;
	
	private LinearLayout linear1;
	private TextView header;
	private CardView cardview1;
	private CardView cardview2;
	private LinearLayout linear2;
	private ImageView imageview1;
	private TextView textview1;
	private Switch themeSwitch;
	private LinearLayout linear3;
	private ImageView imageview2;
	private TextView textview2;
	private Switch dataSaverSwitch;
	
	private SharedPreferences fordark;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.settings);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_app_bar = findViewById(R.id._app_bar);
		_coordinator = findViewById(R.id._coordinator);
		_toolbar = findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				onBackPressed();
			}
		});
		linear1 = findViewById(R.id.linear1);
		header = findViewById(R.id.header);
		cardview1 = findViewById(R.id.cardview1);
		cardview2 = findViewById(R.id.cardview2);
		linear2 = findViewById(R.id.linear2);
		imageview1 = findViewById(R.id.imageview1);
		textview1 = findViewById(R.id.textview1);
		themeSwitch = findViewById(R.id.themeSwitch);
		linear3 = findViewById(R.id.linear3);
		imageview2 = findViewById(R.id.imageview2);
		textview2 = findViewById(R.id.textview2);
		dataSaverSwitch = findViewById(R.id.dataSaverSwitch);
		fordark = getSharedPreferences("darkmode", Activity.MODE_PRIVATE);
		
		themeSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(CompoundButton _param1, boolean _param2) {
				final boolean _isChecked = _param2;
				if (_isChecked) {
					dark = true;
					fordark.edit().putString("darkmode", "true").commit();
					getWindow().setStatusBarColor(0xFF212121);
					getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF212121));
					linear1.setBackgroundColor(0xFF000000);
					themeSwitch.setTextColor(0xFFFFFFFF);
					header.setTextColor(0xFFFFFFFF);
					textview1.setTextColor(0xFFFFFFFF);
					textview2.setTextColor(0xFFFFFFFF);
					cardview1.setCardBackgroundColor(0xFF000000);
					cardview2.setCardBackgroundColor(0xFF000000);
				} else {
					dark = false;
					fordark.edit().putString("darkmode", "false").commit();
					getWindow().setStatusBarColor(0xFF5294C3);
					getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF5294C3));
					cardview1.setCardBackgroundColor(0xFFFFFFFF);
					cardview2.setCardBackgroundColor(0xFFFFFFFF);
					linear1.setBackgroundColor(0xFFFFFFFF);
					themeSwitch.setTextColor(0xFF000000);
					header.setTextColor(0xFF000000);
					textview1.setTextColor(0xFF000000);
					textview2.setTextColor(0xFF000000);
				}
			}
		});
	}
	
	private void initializeLogic() {
		setTitle("Settings");
		if (fordark.getString("darkmode", "").equals("true")) {
			dark = true;
			linear1.setBackgroundColor(0xFF000000);
			themeSwitch.setTextColor(0xFFFFFFFF);
			header.setTextColor(0xFFFFFFFF);
			textview1.setTextColor(0xFFFFFFFF);
			textview2.setTextColor(0xFFFFFFFF);
			cardview1.setCardBackgroundColor(0xFF000000);
			cardview2.setCardBackgroundColor(0xFF000000);
			getWindow().setStatusBarColor(0xFF212121);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF212121));
			themeSwitch.setEnabled(true);
		} else {
			dark = false;
			fordark.edit().putString("darkmode", "false").commit();
			cardview1.setCardBackgroundColor(0xFFFFFFFF);
			linear1.setBackgroundColor(0xFFFFFFFF);
			textview1.setTextColor(0xFF000000);
			textview2.setTextColor(0xFF000000);
			cardview2.setCardBackgroundColor(0xFFFFFFFF);
			themeSwitch.setTextColor(0xFF000000);
			header.setTextColor(0xFF000000);
			getWindow().setStatusBarColor(0xFF5294C3);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF5294C3));
		}
	}
	
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}