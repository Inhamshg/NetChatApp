package com.netchat.app;

import android.animation.*;
import android.app.*;
import android.content.*;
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
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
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

public class GyraActivity extends AppCompatActivity {
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	
	private LinearLayout linear1;
	private LinearLayout linear_actionbar;
	private LinearLayout linear_background;
	private ImageView icon_finish_room;
	private ImageView imageview1;
	private LinearLayout linear5;
	private TextView textview1;
	private TextView text_online_user;
	private LinearLayout linear_loading;
	private LinearLayout linear_send_msg;
	private ListView listview1;
	private TextView text_file_size;
	private LinearLayout linear_reply_info;
	private LinearLayout linear_send_audio;
	private LinearLayout linear_erro_message;
	private LinearLayout linear_edit_msg;
	private LinearLayout linear_border_send;
	private LinearLayout linear9;
	private ImageView icon_cloose_reply;
	private TextView text_name_reply;
	private TextView text_msg_reply;
	private ImageView imageview5;
	private TextView text_min_duration;
	private TextView text_seg_durararion;
	private TextView text_duration_audio;
	private LinearLayout linear_cancel_audio;
	private LinearLayout linear_upload_audio;
	private TextView textview3;
	private ImageView icon_cancel_audio;
	private ImageView imageview6;
	private ImageView imageview7;
	private TextView textview5;
	private ImageView imageview4;
	private TextView textview4;
	private EditText edittext1;
	private ImageView imageview3;
	private LinearLayout linear_button_send;
	private ImageView imageview2;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.gyra);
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
		linear_actionbar = findViewById(R.id.linear_actionbar);
		linear_background = findViewById(R.id.linear_background);
		icon_finish_room = findViewById(R.id.icon_finish_room);
		imageview1 = findViewById(R.id.imageview1);
		linear5 = findViewById(R.id.linear5);
		textview1 = findViewById(R.id.textview1);
		text_online_user = findViewById(R.id.text_online_user);
		linear_loading = findViewById(R.id.linear_loading);
		linear_send_msg = findViewById(R.id.linear_send_msg);
		listview1 = findViewById(R.id.listview1);
		text_file_size = findViewById(R.id.text_file_size);
		linear_reply_info = findViewById(R.id.linear_reply_info);
		linear_send_audio = findViewById(R.id.linear_send_audio);
		linear_erro_message = findViewById(R.id.linear_erro_message);
		linear_edit_msg = findViewById(R.id.linear_edit_msg);
		linear_border_send = findViewById(R.id.linear_border_send);
		linear9 = findViewById(R.id.linear9);
		icon_cloose_reply = findViewById(R.id.icon_cloose_reply);
		text_name_reply = findViewById(R.id.text_name_reply);
		text_msg_reply = findViewById(R.id.text_msg_reply);
		imageview5 = findViewById(R.id.imageview5);
		text_min_duration = findViewById(R.id.text_min_duration);
		text_seg_durararion = findViewById(R.id.text_seg_durararion);
		text_duration_audio = findViewById(R.id.text_duration_audio);
		linear_cancel_audio = findViewById(R.id.linear_cancel_audio);
		linear_upload_audio = findViewById(R.id.linear_upload_audio);
		textview3 = findViewById(R.id.textview3);
		icon_cancel_audio = findViewById(R.id.icon_cancel_audio);
		imageview6 = findViewById(R.id.imageview6);
		imageview7 = findViewById(R.id.imageview7);
		textview5 = findViewById(R.id.textview5);
		imageview4 = findViewById(R.id.imageview4);
		textview4 = findViewById(R.id.textview4);
		edittext1 = findViewById(R.id.edittext1);
		imageview3 = findViewById(R.id.imageview3);
		linear_button_send = findViewById(R.id.linear_button_send);
		imageview2 = findViewById(R.id.imageview2);
	}
	
	private void initializeLogic() {
	}
	
	public class Listview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.layout_chat_room, null);
			}
			
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final LinearLayout linear_show_event = _view.findViewById(R.id.linear_show_event);
			final LinearLayout linear12 = _view.findViewById(R.id.linear12);
			final LinearLayout linear_ballon = _view.findViewById(R.id.linear_ballon);
			final TextView textview1 = _view.findViewById(R.id.textview1);
			final LinearLayout linear_reply = _view.findViewById(R.id.linear_reply);
			final ImageView fhoto = _view.findViewById(R.id.fhoto);
			final TextView text_description_img = _view.findViewById(R.id.text_description_img);
			final LinearLayout linear_audio = _view.findViewById(R.id.linear_audio);
			final LinearLayout linear_info_checked = _view.findViewById(R.id.linear_info_checked);
			final LinearLayout linear_border = _view.findViewById(R.id.linear_border);
			final ImageView image_reply_message = _view.findViewById(R.id.image_reply_message);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final TextView text_name_reply = _view.findViewById(R.id.text_name_reply);
			final TextView text_expanded = _view.findViewById(R.id.text_expanded);
			final LinearLayout linear_expanded = _view.findViewById(R.id.linear_expanded);
			final TextView text_expandable = _view.findViewById(R.id.text_expandable);
			final TextView text_msg_reply = _view.findViewById(R.id.text_msg_reply);
			final ImageView imageview1 = _view.findViewById(R.id.imageview1);
			final LinearLayout linear8 = _view.findViewById(R.id.linear8);
			final SeekBar seekbar1 = _view.findViewById(R.id.seekbar1);
			final LinearLayout linear11 = _view.findViewById(R.id.linear11);
			final TextView text_audio_duration = _view.findViewById(R.id.text_audio_duration);
			final ImageView icon_check_msg_audio = _view.findViewById(R.id.icon_check_msg_audio);
			final TextView text_watch_msg_audio = _view.findViewById(R.id.text_watch_msg_audio);
			final TextView text_msg_chat = _view.findViewById(R.id.text_msg_chat);
			final LinearLayout linear14 = _view.findViewById(R.id.linear14);
			final ImageView icon_check_msg = _view.findViewById(R.id.icon_check_msg);
			final TextView text_watch_msg = _view.findViewById(R.id.text_watch_msg);
			final TextView text_event_chat = _view.findViewById(R.id.text_event_chat);
			
			return _view;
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